public class GitLabConnection {
    public String name;
    public Map<String, Map<Item, GitLabClient>> clients;

    public GitLabConnection(String name) {
        this.name = name;
        this.clients = new Map<>();
    }

    public GitLabConnection(String name, Map<String, Map<Item, GitLabClient>> clients) {
        this.name = name;
        this.clients = clients;
    }

    public String getName() {
        return name;
    }

    public GitLabClient getClient(Item i, String jobId) {
        Map<Item, GitLabClient> r = clients.get(jobId);
        if (r != null) {
            return r.get(i);
        }
        return null;
    }

    private static boolean object_equals(String s1, String s2) {
        if (s1 == null) return s2 == null;
        if (s1 == null) return s2 == null;
        return s1.equals(s2);
    }
//

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GitLabConnection))
            return false;
        GitLabConnection other = (GitLabConnection) o;
        return object_equals(other.name, name)
                && Utils.REVAMP_equals_String_Map_Item_GitlabClient(clients, other.clients);
    }
}