
public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        System.out.println("put");
        map.put(1, "entry1");
        map.put(2, "entry2");
        map.put(3, "entry3");
        map.put(9, "entry4");
        map.put(10, "entry5");
        System.out.println(map);

        System.out.println("put при существующем ключе");
        map.put(2, "entry2.1");
        System.out.println(map);

        System.out.println("Расширение массива бакетов при maxBucketSize >= tableLength / 2");
        map.put(18, "entry6");
        map.put(26, "entry7");
        map.put(34, "entry8");
        System.out.println(map);

        System.out.println("get");
        System.out.println(map.get(1));
        System.out.println(map.get(2));

        System.out.println("\nget при несуществующем ключе");
        System.out.println(map.get(999));

        System.out.println("remove");
        map.remove(1);
        map.remove(10);
        map.remove(18);
        System.out.println(map);

        System.out.println("remove несуществующей пары");
        System.out.println("size = " + map.getSize());
        System.out.println(map.remove(999));
        System.out.println("size = " + map.getSize());
    }
}