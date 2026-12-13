package dsa;

class MapUsingHash{
    private Entity[] entities;

    public MapUsingHash() {
        entities = new Entity[100];
    }

    public void put(String key, String value){
        int hash=Math.abs(key.hashCode()%entities.length);
        entities[hash]= new Entity(key, value);


    }
    public String get(String key){
        int hash=Math.abs(key.hashCode()%entities.length);
        if (entities[hash]!=null&& entities[hash].key.equals(key)){
            return  entities[hash].value;

        }
        return  null;

    }
    public void remove(String key){
        int hash=Math.abs(key.hashCode()%entities.length);
        if (entities[hash]!=null&&entities[hash].key.equals(key)){
            entities[hash]=null;
        }

    }
    private class Entity{
        String key;
        String value;

        public Entity(String key, String value){
            this.key=key;
            this.value=value;

        }
    }
}


public class hashmap {
    public static void main(String[] args) {
        MapUsingHash map= new  MapUsingHash();

map.put("mango","ling of fruits");
map.put("apple","a sweet red fruit");
map.put("lichhi", "anuj's fav fruit");
        System.out.println(map);










      //  HashMap<String,Integer>map=new HashMap<>();
        //map.put("anuj",14);
       // map.put("kunal",24);
       // System.out.println(map.get("kunal"));

        //System.out.println(map.getOrDefault("deepak", 23));
        //System.out.println(map.containsKey("anuj"));
      //  HashSet<Integer>set= new HashSet<>();
      //  set.add(13);
       // set.add(11);
       // set.add(13);
        // System.out.println(set);
    }
}
