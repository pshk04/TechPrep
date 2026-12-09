package LLD.CloudStorage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CloudStorage {

    private Map<String, File> filesMap;
    private Map<String, Owner> ownersMap;

    public CloudStorage() {
        this.filesMap = new HashMap<>();
        this.ownersMap = new HashMap<>();
    }

    public String addFile(String name, int size) {

        if(!this.filesMap.containsKey(name)){
            List<File> filesOwnedList = new ArrayList<>();
            File file = new File(name, size, null);
            this.filesMap.put(name, file);
            return name +"("+size+")";
        }
        return "false";
    }

    public String addFileBy(String name, int size, String owner) {

        if(!this.filesMap.containsKey(name)){
            List<File> filesOwnedList;
            Owner fileOwner = null;
            if(this.ownersMap.containsKey(owner)) {
                fileOwner = this.ownersMap.get(owner);
                int capacity = fileOwner.getCapacity();
                int currentCapacity = this.ownersMap.get(owner).getCurrentCapacity();

                if((currentCapacity > 0) && (capacity < (currentCapacity + size))){
                    return "false";
                }else{
                    File file = new File(name, size, fileOwner);
                    this.filesMap.put(name, file);
                    filesOwnedList = fileOwner.getFilesOwnedList();
                    filesOwnedList.add(file);
                    return name +"("+size+")";
                }
            }else {
                filesOwnedList = new ArrayList<>();
                fileOwner = new Owner(filesOwnedList, 0, owner);
                File file = new File(name, size, fileOwner);
                filesOwnedList.add(file);
                fileOwner.setFilesOwnedList(filesOwnedList);
                this.filesMap.put(name, file);
                this.ownersMap.put(owner, fileOwner);
                return name +"("+size+")";
            }
        }else{
            return "false";
        }
    }

    public String getFile(String name) {

        if(this.filesMap.containsKey(name)){
            File file = this.filesMap.get(name);
            if(file.getOwner() != null){
                return file.getName() +"("+ file.getSize() +", "+file.getOwner().getName()+")";
            }else{
                return file.getName() +"("+ file.getSize() +")";
            }
        }
        return "";
    }

    public String copyFile(String source, String dest) {

        if(this.filesMap.containsKey(source) && !this.filesMap.containsKey(dest)){
            File sourceFile = this.filesMap.get(source);
            File destFile = new File(dest,sourceFile.getSize(),sourceFile.getOwner());

            Owner owner = sourceFile.getOwner();

            if(owner != null) {
                if ((owner.getCapacity() > 0) && (owner.getCurrentCapacity() + sourceFile.getSize()) <= owner.getCapacity()) {
                    List<File> fileList = owner.getFilesOwnedList();
                    fileList.add(destFile);
                    this.filesMap.put(dest, destFile);

                    if (destFile.getOwner() != null) {
                        return destFile.getName() + "(" + destFile.getSize() + ", " + destFile.getOwner().getName() + ")";
                    } else {
                        return destFile.getName() + "(" + destFile.getSize() + ")";
                    }
                } else if (owner.getCapacity() == 0) {
                    List<File> fileList = owner.getFilesOwnedList();
                    fileList.add(destFile);
                    this.filesMap.put(dest, destFile);

                    if (destFile.getOwner() != null) {
                        return destFile.getName() + "(" + destFile.getSize() + ", " + destFile.getOwner().getName() + ")";
                    } else {
                        return destFile.getName() + "(" + destFile.getSize() + ")";
                    }
                }
            }else{
                this.filesMap.put(dest, destFile);
                if (destFile.getOwner() != null) {
                    return destFile.getName() + "(" + destFile.getSize() + ", " + destFile.getOwner().getName() + ")";
                } else {
                    return destFile.getName() + "(" + destFile.getSize() + ")";
                }
            }
        }
        return "false";
    }

    public String removeFile(String name) {

        if(this.filesMap.containsKey(name)){
            File file = this.filesMap.get(name);
            Owner owner = file.getOwner();

            if(file.getOwner() != null && owner.getFilesOwnedList().size() > 0) {
                File fileToRemove = null;
                List<File> fileList = owner.getFilesOwnedList();

                for (File currentFile : fileList) {
                    if (file.getName().equals(name)) {
                        fileToRemove = currentFile;
                        break;
                    }
                }
                fileList.remove(fileToRemove);
            }

            this.filesMap.remove(name);

            if(file.getOwner() != null){
                return file.getName() +"("+ file.getSize() +", "+file.getOwner().getName()+")";
            }else{
                return file.getName() +"("+ file.getSize() +")";
            }
        }
        return "";
    }

    public String changeOwnership(String name, String newOwner) {
        Owner newFileOwner = null, currentOwner = null;

        if(this.filesMap.containsKey(name)){
            File file = this.filesMap.get(name);

            if(file.getOwner() != null && file.getOwner().equals(newOwner)){
                return file.getName() +"("+ file.getSize() +", "+file.getOwner().getName()+")";
            }else {
                if (this.ownersMap.containsKey(newOwner)) {
                    newFileOwner = this.ownersMap.get(newOwner);
                    if ((newFileOwner.getCapacity() != 0) && (newFileOwner.getCapacity() <= (newFileOwner.getCurrentCapacity() + file.getSize()))) {
                        return "false";
                    }
                } else {
                    List<File> fileList = new ArrayList<>();
                    fileList.add(file);
                    newFileOwner = new Owner(fileList, 0, newOwner);
                    this.ownersMap.put(newOwner, newFileOwner);
                }
                currentOwner = file.getOwner();
                List<File> fileList = currentOwner.getFilesOwnedList();
                File fileToRemove = null;

                for (File currentFile : fileList) {
                    if (currentFile.getName().equals(name)) {
                        fileToRemove = currentFile;
                        break;
                    }
                }
                fileList.remove(fileToRemove);
                currentOwner.setFilesOwnedList(fileList);
                file.setOwner(newFileOwner);

                if (file.getOwner() != null) {
                    return file.getName() + "(" + file.getSize() + ", " + file.getOwner().getName() + ")";
                } else {
                    return file.getName() + "(" + file.getSize() + ")";
                }
            }
        }
        return "false";
    }

    public String setCapacity(String owner, int capacity) {
        if(this.ownersMap.containsKey(owner)){
            Owner fileOwner = this.ownersMap.get(owner);
            if(fileOwner.getCurrentCapacity() <= capacity){
                fileOwner.setCapacity(capacity);
                return "true";
            }else{
                return "false";
            }
        }else{
            List<File> fileList = new ArrayList<>();
            Owner fileOwner = new Owner(fileList, capacity, owner);
            this.ownersMap.put(owner, fileOwner);
            return "true";
        }
    }

    public String getCapacity(String owner) {
        if(this.ownersMap.containsKey(owner)){
            Owner currentFileOwner = this.ownersMap.get(owner);
            if(currentFileOwner.getCapacity() == 0){
                return "unlimited";
            }else{
                return Math.abs(currentFileOwner.getCurrentCapacity() - currentFileOwner.getCapacity())+"";
            }
        }
        return "unlimited";
    }

    public static void main(String[] args) {

        CloudStorage cs = new CloudStorage();

        System.out.println(cs.addFile("file1.txt", 100));
        System.out.println(cs.addFileBy("file2.txt", 200, "alice"));
        System.out.println(cs.getFile("file1.txt"));
        System.out.println(cs.getFile("file2.txt"));
        System.out.println(cs.copyFile("file2.txt", "file3.txt"));
        System.out.println(cs.removeFile("file1.txt"));
        System.out.println(cs.getFile("file1.txt"));
        System.out.println(cs.getCapacity("alice"));

        System.out.println();


        cs = new CloudStorage();

        System.out.println(cs.addFileBy("doc.txt", 500, "bob"));
        System.out.println(cs.setCapacity("bob", 800));
        System.out.println(cs.addFileBy("img.png", 300, "bob"));
        System.out.println(cs.addFileBy("big.zip", 100, "bob"));
        System.out.println(cs.getCapacity("bob"));
        System.out.println(cs.changeOwnership("doc.txt", "carol"));
        System.out.println(cs.getCapacity("bob"));

        System.out.println();

        cs = new CloudStorage();

        System.out.println(cs.addFileBy("x.dat", 400, "dave"));
        System.out.println(cs.setCapacity("dave", 700));
        System.out.println(cs.copyFile("x.dat", "y.dat"));
        System.out.println(cs.getCapacity("dave"));

        System.out.println();

        cs = new CloudStorage();
        System.out.println(cs.addFile("src.txt", 50));
        System.out.println(cs.copyFile("src.txt", "dst1.txt"));
        System.out.println(cs.copyFile("src.txt", "dst1.txt"));
        System.out.println(cs.removeFile("dst1.txt"));
        System.out.println(cs.getFile("dst1.txt"));
        System.out.println(cs.getFile("src.txt"));

        System.out.println();

        System.out.println();

        cs = new CloudStorage();
        System.out.println(cs.setCapacity("zara", 100));
        System.out.println(cs.addFileBy("small.txt", 30, "zara"));
        System.out.println(cs.addFileBy("med.txt",60,"zara"));
        System.out.println(cs.removeFile("small.txt"));
        System.out.println(cs.addFileBy("large.txt",70,"zara"));
        System.out.println(cs.getCapacity("zara"));

    }
}
