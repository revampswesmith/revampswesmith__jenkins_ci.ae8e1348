public class Utils {


    private static boolean REVAMP_itemeq(Item o1, Item o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.REVAMP_equals(o2);
    }
    private static boolean REVAMP_streq(String o1, String o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    private static boolean REVAMP_GitLabClienteq(GitLabClient o1, GitLabClient o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.REVAMP_equals(o2);
    }

//    @Override
//    public boolean equals(Object other) {
//        if (other == null) return false;
//        if (!(other instanceof Map)) return false;
//        Map<K, V> other_map = (Map<K, V>) other;
//        if (ob_eq(k1, other_map.k1)) {
//            if (!ob_eq(v1, other_map.v1)) return false;
//            if (ob_eq(k2, other_map.k2)) {
//                return ob_eq(v2, other_map.v2);
//            }
//        } else {
//            if (ob_eq(k1, other_map.k2)) {
//                if (!ob_eq(v1, other_map.v2)) return false;
//                if (ob_eq(k2, other_map.k1)) {
//                    return ob_eq(v2, other_map.v1);
//                }
//            }
//        }
//        return false;
//    }

    public static boolean REVAMP_equals_Map_Item_GitlabClient(Map<Item, GitLabClient> o1, Map<Item, GitLabClient> o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        Item k1Str = (Item) o1.REVAMP_getK1();
        Item k2Str = (Item) o1.REVAMP_getK2();
        Item otherk1Str = (Item) o2.REVAMP_getK1();
        Item otherk2Str = (Item) o2.REVAMP_getK2();

        GitLabClient v1 = o1.REVAMP_getV1();
        GitLabClient v2 = o1.REVAMP_getV2();

        GitLabClient otherv1 = o2.REVAMP_getV1();
        GitLabClient otherv2 = o2.REVAMP_getV2();
        if (REVAMP_itemeq(k1Str, otherk1Str)) {
            if (!REVAMP_GitLabClienteq(v1, otherv1)) return false;
            if (REVAMP_itemeq(k2Str, otherk2Str)) {
                if (!REVAMP_GitLabClienteq(v2, otherv2)) return false;
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean REVAMP_equals_String_Map_Item_GitlabClient(Map<String, Map<Item, GitLabClient>> o1, Map<String, Map<Item, GitLabClient>> o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        String k1Str = (String) o1.REVAMP_getK1();
        String k2Str = (String) o1.REVAMP_getK2();
        String otherk1Str = (String) o2.REVAMP_getK1();
        String otherk2Str = (String) o2.REVAMP_getK2();

        Map<Item, GitLabClient> v1 = o1.REVAMP_getV1();
        Map<Item, GitLabClient> v2 = o1.REVAMP_getV2();

        Map<Item, GitLabClient> otherv1 = o2.REVAMP_getV1();
        Map<Item, GitLabClient> otherv2 = o2.REVAMP_getV2();
        if (REVAMP_streq(k1Str, otherk1Str)) {
            if (!REVAMP_equals_Map_Item_GitlabClient(v1, otherv1)) return false;
            if (REVAMP_streq(k2Str, otherk2Str)) {
                if (!REVAMP_equals_Map_Item_GitlabClient(v2, otherv2)) return false;
                return true;
            }
            return false;
        }
        return false;
    }
}