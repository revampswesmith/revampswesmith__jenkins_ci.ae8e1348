public class GitLabClient {
    String conn;

    public GitLabClient(String s) {
        conn = s;
    }


    private static boolean object_equals(String s1, String s2) {
        if (s1 == null) return s2 == null;
        if (s2 == null) return s1 == null;
        return s1.equals(s2);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GitLabClient))
            return false;
        GitLabClient other = (GitLabClient) o;
        return object_equals(conn, other.conn);
    }
    public boolean REVAMP_equals(Object o) {
        if (!(o instanceof GitLabClient))
            return false;
        GitLabClient other = (GitLabClient) o;
        return object_equals(conn, other.conn);
    }
}