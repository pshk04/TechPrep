package LLD.CloudStorage;

import java.util.List;

public class Owner {

    private String name;
    private int capacity;
    private List<File> filesOwnedList;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<File> getFilesOwnedList() {
        return filesOwnedList;
    }

    public void setFilesOwnedList(List<File> filesOwnedList) {
        this.filesOwnedList = filesOwnedList;
    }

    public Owner(List<File> filesOwnedList, int capacity, String name) {
        this.filesOwnedList = filesOwnedList;
        this.capacity = capacity;
        this.name = name;
    }

    public int getCurrentCapacity(){
        int currentCapacity = 0;
        List<File> filesList = this.getFilesOwnedList();

        for(File file : filesList){
            currentCapacity += file.getSize();
        }

        return currentCapacity;
    }
}
