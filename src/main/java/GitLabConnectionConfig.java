import java.util.Iterator;

public class GitLabConnectionConfig  {

    public boolean useAuthenticatedEndpoint;
    public List<GitLabConnection> connections;


    public GitLabConnectionConfig() {
        this.connections = new List<>();
        this.useAuthenticatedEndpoint = true;
    }

    public void VOLT_GitLabConnectionConfigCons(List<GitLabConnection> l) {
        this.connections = l;
    }

    public boolean isUseAuthenticatedEndpoint() {
        return useAuthenticatedEndpoint;
    }

    public void setUseAuthenticatedEndpoint(boolean useAuthenticatedEndpoint) {
        this.useAuthenticatedEndpoint = useAuthenticatedEndpoint;
    }

    public List<GitLabConnection> getConnections() {
        return connections;
    }

    public void addConnection(GitLabConnection connection) {
        if (connection.name == null)
            return;
        connections.add(connection);
//        connectionMap.put(connection.getName(), connection);
    }

    public void setConnections(List<GitLabConnection> newConnections) {
        for (GitLabConnection connection: newConnections) {
            connections.add(connection);
        }
    }

    public GitLabClient getClient(String connectionName, Item item, String jobCredentialId) {
        GitLabClient ret = null;
        for(GitLabConnection conn : connections) {
            if (conn.name.equals(connectionName)) {
                ret = conn.getClient(item, jobCredentialId);
                break;
            }
        }
        return ret;
    }
}
