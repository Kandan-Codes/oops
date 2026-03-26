package encapsulation.module2;

public class Smartphone {

    private String mobileBrand;
    private String mobileModel;
    private int storageCapacity;

    Smartphone(String mobileBrand, String mobileModel, int storageCapacity) {
        this.mobileBrand = mobileBrand;
        this.mobileModel = mobileModel;
        this.storageCapacity = storageCapacity;
    }

    public void setMobileBrand(String mobileBrand) {
        this.mobileBrand = mobileBrand;
    }

    public void setMobileModel(String mobileModel) {
        this.mobileModel = mobileModel;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public String getMobileBrand() { return this.mobileBrand; }
    public String getMobileModel() { return this.mobileModel; }
    public int getStorageCapacity() { return this.storageCapacity; }

    public void increaseStorage(int newStorage) {
        this.storageCapacity += newStorage;
    }

}
