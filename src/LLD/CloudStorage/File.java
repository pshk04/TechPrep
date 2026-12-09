package LLD.CloudStorage;

public class File {

    private String name;
    private int size;
    private Owner owner;

    public File(String name, int size, Owner owner) {
        this.name = name;
        this.size = size;
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}
