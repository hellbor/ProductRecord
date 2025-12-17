public record ProductRecord (String name, double price){
    public ProductRecord {
        if(name == null || name.isEmpty())
            throw new IllegalArgumentException("name не может быть null или empty");
        if(price < 0)
            throw new IllegalArgumentException("price не может быть отрицательным");
    }
}
