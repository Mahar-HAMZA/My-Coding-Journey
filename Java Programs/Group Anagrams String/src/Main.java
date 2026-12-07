import java.util.*;
public class Main {
    public static List<List<String>> groupAnagrams(String[] arr) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String word : arr){
            char[] chars=word.toCharArray();
            Arrays.sort(chars);
            String words=new String(chars);

            if(!map.containsKey(words)){
                map.put(words, new ArrayList<>());
            }
            map.get(words).add(word);
        }
        List<List<String>> list=new ArrayList<>(map.values());
        return list;
    }

    public static void main(String[] args) {

        String[] arr = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = groupAnagrams(arr);
        System.out.println(result);
    }
}
