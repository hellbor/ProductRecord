void main() {
    tryProduct("phone",109900);
    tryProduct("watch",-59900);
    tryProduct("",29900);
}

void tryProduct(String name, double price) {
    try{
        //tryProduct(name, price);
        ProductRecord product = new ProductRecord(name, price);
        System.out.println(name.toString());
    }catch (IllegalArgumentException exception) {
        System.out.println("Ошибка: " + exception.getMessage());
    }
}