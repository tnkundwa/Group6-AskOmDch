package awesomecucumber.domainobjects;

public class Category {
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Category(String category) {
        this.category = category;
    }

    private String category;
}
