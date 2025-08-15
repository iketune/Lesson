import java.util.*;

/**
 * Lesson06
 */
class Lesson06 {
    public static void main(String[] args) {

        // 課題1
        List<String> list = new ArrayList<>(List.of("要素1", "要素2", "要素3"));

        // 課題2
        list.add("要素4");

        // 課題3
        System.out.println(list.get(3));

        // 課題4
        Map<String, String> testMap = new HashMap<String, String>(Map.of(
            "name", "daiki",
            "age" , "25"
        ));

        // 課題5
        testMap.put("male", "men");

        // 課題6
        System.out.println(testMap.get("male"));

        // 課題7
        List<Map<String, Object>> nestedMapList = new ArrayList<>(
            List.of(new HashMap<String, Object>(Map.of(
                "name", "taro",
                "age", 20,
                "from", "tyokyo"
                )
            ), new HashMap<String, Object>(Map.of(
                "name", "jiro",
                "age", 25,
                "from", "osaka"
            )), new HashMap<String, Object>(Map.of(
                "name", "saburo",
                "age", 30,
                "from", "aichi"
            )))
        );
        for(Map<String, Object> map : nestedMapList) {
            System.out.println(map);
        }
    }
}
