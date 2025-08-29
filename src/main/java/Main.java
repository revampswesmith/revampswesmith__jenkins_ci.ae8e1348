import org.sosy_lab.sv_benchmarks.Verifier;
import java.util.Iterator;
public class Main {
    public static void main(String[] args) {
//        testConstructor();
//        testAddConnection();
//        testSetConnections();
//        testGetClient();
    }

    public static void testConstructor() {
        GitLabConnectionConfig o = new GitLabConnectionConfig();
        Verifier.assume(cex_harness(o));
        GitLabConnectionConfigNew n = new GitLabConnectionConfigNew();
        assert(check(o, n));
//        assert (c.consistencyCheck());
    }

    public static void testAddConnection() {
        GitLabConnectionConfig o = nondetGitLabConnectionConfig(0);
        GitLabConnectionConfigNew n = nondetGitLabConnectionConfigNew(0);
        Verifier.assume(check(o, n));
        GitLabConnection v0 = nondetGitLabConnection(0);
        o.addConnection(v0);
        Verifier.assume(cex_harness(o));
        n.addConnection(v0);
        assert(check(o, n));
    }

    public static void testSetConnections() {
        GitLabConnectionConfig o = nondetGitLabConnectionConfig(0);
        GitLabConnectionConfigNew n = nondetGitLabConnectionConfigNew(0);
        Verifier.assume(check(o, n));
        List<GitLabConnection> v0 = nondetList_GitLabConnection(1);
        o.setConnections(v0);
        Verifier.assume(cex_harness(o));
        n.setConnections(v0);
        assert(check(o, n));
    }

    public static void testGetConnections() {
        GitLabConnectionConfig o = nondetGitLabConnectionConfig(1);
        GitLabConnectionConfigNew n = nondetGitLabConnectionConfigNew(1);
        Verifier.assume(check(o, n));
        List<GitLabConnection> r1 = o.getConnections();
        Verifier.assume(cex_harness(o));
        List<GitLabConnection> r2 = n.getConnections();
        assert(check(o, n));
        assert(r1.REVAMP_equals(r2));
    }

    public static void testGetClient() {
        GitLabConnectionConfig o = nondetGitLabConnectionConfig(1);
        GitLabConnectionConfigNew n = nondetGitLabConnectionConfigNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetString(Verifier.nondetInt());
        Item v1 = nondetItem();
        String v2 = nondetString(Verifier.nondetInt());
        GitLabClient r1 = o.getClient(v0, v1, v2);
        Verifier.assume(cex_harness(o));
        GitLabClient r2 = n.getClient(v0, v1, v2);
        assert(check(o, n));
        if (r1 == null)
            assert r2 == null;
        else
            assert(r1.REVAMP_equals(r2));
    }

    public static GitLabConnectionConfig nondetGitLabConnectionConfig(int depth) {
        GitLabConnectionConfig r = new GitLabConnectionConfig();
        int i = 0;
        if (i < depth) {
            i++;
            if (Verifier.nondetBoolean()) {
                GitLabConnection v0 = nondetGitLabConnection(depth);
                r.addConnection(v0);
            }
            if (i < depth) {
                if (Verifier.nondetBoolean()) {
                    GitLabConnection v0 = nondetGitLabConnection(depth);
                    r.addConnection(v0);
                }
            }
        }
        return r;
    }

    public static GitLabConnectionConfigNew nondetGitLabConnectionConfigNew(int depth) {
        Map<String, GitLabConnection> v0 = nondetMap_String_GitLabConnection(depth);
        return new GitLabConnectionConfigNew(v0, Verifier.nondetBoolean());
    }

    public static boolean cex_harness(GitLabConnectionConfig o) {
        GitLabConnectionConfigNew n = nondetGitLabConnectionConfigNew(1);
        return check(o, n);
    }

    public static Map<String, GitLabConnection> nondetMap_String_GitLabConnection(int depth) {
        Map<String, GitLabConnection> r = new Map<>();
        int i = 0;
        // manually unroll because jbmc took too long :(
        if (i < depth) {
            i++;
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(Verifier.nondetInt());
                GitLabConnection v1 = nondetGitLabConnection(depth);
                r.put(v0, v1);
            }
            if (i < depth) {
                if (Verifier.nondetBoolean()) {
                    String v0 = nondetString(Verifier.nondetInt());
                    GitLabConnection v1 = nondetGitLabConnection(depth);
                    r.put(v0, v1);
                }
            }
        }
        return r;
    }

    public static List<GitLabConnection> nondetList_GitLabConnection(int depth) {
        List<GitLabConnection> r = new List<>();
        if (Verifier.nondetBoolean()) {
            GitLabConnection c = nondetGitLabConnection(depth);
            r.add(c);
        }
        return r;
    }

    public static GitLabConnection nondetGitLabConnection(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        if (Verifier.nondetBoolean()) {
            return new GitLabConnection(v0);
        } else {
            Map<String, Map<Item, GitLabClient>> v1 = nondetMap_String_Map_Item_GitlabClient(depth);
            return new GitLabConnection(v0, v1);
        }
    }

    public static Item nondetItem() {
        return new Item(Verifier.nondetInt());
    }

    public static Map<String, Map<Item, GitLabClient>> nondetMap_String_Map_Item_GitlabClient(int depth) {
        Map<String, Map<Item, GitLabClient>> r = new Map<>();
        if (Verifier.nondetBoolean()) {
            String v0 = nondetString(Verifier.nondetInt());
            Map<Item, GitLabClient> v1 = nondetMap_Item_GitlabClient(depth);
            r.put(v0, v1);
        }
        return r;
    }

    public static Map<Item, GitLabClient> nondetMap_Item_GitlabClient(int depth) {
        Map<Item, GitLabClient> r = new Map<>();
        if (Verifier.nondetBoolean()) {
            Item v0 = nondetItem();
            GitLabClient v1 = nondetGitLabClient();
            r.put(v0, v1);
        }
        return r;
    }

    public static GitLabClient nondetGitLabClient() {
        return new GitLabClient(nondetString(Verifier.nondetInt()));
    }




    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static Map<String, Map<Item, GitLabClient>> genRandomClientMap(String s,
                                                                          Item i,
                                                                          GitLabClient g,
                                                                          boolean b1, boolean b2) {
        Map<String, Map<Item, GitLabClient>> m = new Map<>();
        if (b1) {
            Map<Item, GitLabClient> mi = new Map<>();
            m.put(s, mi);
            if (b2) {
                mi.put(i, g);
            }
        }
        return m;
    }

    public static List<GitLabConnection> genConnectionList(GitLabConnection c, boolean b) {
        List<GitLabConnection> l = new List<>();
        if (b) {
            l.add(c);
        }
        return l;
    }
    public static List<GitLabConnection> genConnectionListFull(GitLabConnection c1,
                                                               GitLabConnection c2,
                                                               boolean b1, boolean b2) {
        List<GitLabConnection> l = new List<>();
        if (b1) {
            l.add(c1);
        }
        if (b2) {
            l.add(c2);
        }
        return l;
    }


    public static Map<String, GitLabConnection> genConnectionMap(GitLabConnection c, boolean b) {
        Map<String, GitLabConnection> m = new Map<>();
        if (b) {
            m.put(c.getName(), c);
        }
        return m;
    }

//    public static void tesAddConnection() {
//        GitLabConnection conn = genConnection(Verifier.nondetBoolean());
//        List<GitLabConnection> connList = genGitLabConnectionList(conn, Verifier.nondetBoolean());
//        Map<String, GitLabConnection> connMap = genGitLabConnectionMap(conn, Verifier.nondetBoolean());
//        GitLabConnectionConfig c = new GitLabConnectionConfig(connList, connMap);
//        Verifier.assume(c.consistencyCheck());
//        GitLabConnection conn1 = genConnection1(Verifier.nondetBoolean());
//        c.addConnection(conn1);
//        assert(c.consistencyCheck());
//    }
//
//    public static void tesAddConnections() {
//        GitLabConnection conn = genConnection(Verifier.nondetBoolean());
//        List<GitLabConnection> connList = genGitLabConnectionList(conn, Verifier.nondetBoolean());
//        Map<String, GitLabConnection> connMap = genGitLabConnectionMap(conn, Verifier.nondetBoolean());
//        GitLabConnectionConfig c = new GitLabConnectionConfig(connList, connMap);
//        Verifier.assume(c.consistencyCheck());
//        GitLabConnection conn1 = genConnection1(Verifier.nondetBoolean());
//        List<GitLabConnection> connList1 = genGitLabConnectionList(conn1, Verifier.nondetBoolean());
//        c.setConnections(connList1);
//        assert(c.check());
//    }

    private static boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static boolean check(GitLabConnectionConfig o, GitLabConnectionConfigNew n) {
        if (o.connections == null || n.connectionMap == null || o.useAuthenticatedEndpoint != n.useAuthenticatedEndpoint) return false;
        if (o.connections.size() != n.connectionMap.size()) return false;
        for (GitLabConnection conn : o.connections) {
            GitLabConnection connOther = n.connectionMap.get(conn.getName());
            if (!conn.equals(connOther)) return false;
        }
        return true;
    }
}