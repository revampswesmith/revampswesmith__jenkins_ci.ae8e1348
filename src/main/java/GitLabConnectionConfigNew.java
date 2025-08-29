

public class GitLabConnectionConfigNew  {

    public boolean useAuthenticatedEndpoint;
    public Map<String, GitLabConnection> connectionMap;

    public GitLabConnectionConfigNew() {
        this.connectionMap = new Map<>();
        this.useAuthenticatedEndpoint = true;
    }

    public void VOLT_GitLabConnectionConfigNewCons(Map<String, GitLabConnection> map) {
        this.connectionMap = map;
    }

    public GitLabConnectionConfigNew(Map<String, GitLabConnection> v0, boolean v1) {
        connectionMap = v0;
        useAuthenticatedEndpoint = v1;
    }
    public boolean isUseAuthenticatedEndpoint() {
        return useAuthenticatedEndpoint;
    }

    public void setUseAuthenticatedEndpoint(boolean useAuthenticatedEndpoint) {
        this.useAuthenticatedEndpoint = useAuthenticatedEndpoint;
    }

    public List<GitLabConnection> getConnections() {
        List<GitLabConnection> conns = new List<>();
        for (String name : connectionMap) {
            conns.add(connectionMap.get(name));
        }
        return conns;
    }

    public void addConnection(GitLabConnection connection) {
        connectionMap.put(connection.getName(), connection);
    }

    public void setConnections(List<GitLabConnection> newConnections) {
        for (GitLabConnection connection: newConnections) {
            connectionMap.put(connection.getName(), connection);
        }
    }

    public GitLabClient getClient(String connectionName, Item item, String jobCredentialId) {
        if (!connectionMap.containsKey(connectionName)) {
            return null;
        }
        return connectionMap.get(connectionName).getClient(item, jobCredentialId);
    }
}
