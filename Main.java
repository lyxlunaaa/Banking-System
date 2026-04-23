public class Main {
    public static void main(String[] args) {
        HashTable ht = new HashTable();
        ht.insert(15);
        ht.insert(11);
        ht.insert(27);
        ht.insert(8);
        ht.insert(12);

        System.out.println("Hash Table:");
        ht.display();

        System.out.println();
        System.out.println("Search for key 27: " + (ht.search(27) ? "Found" : "Not Found"));
        System.out.println("Search for key 30: " + (ht.search(30) ? "Found" : "Not Found"));
    }
}

