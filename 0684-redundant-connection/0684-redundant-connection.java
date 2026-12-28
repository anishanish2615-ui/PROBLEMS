class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        int[]parent=new int[n+1];

        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int []edge:edges){
            int v=edge[0];
            int u=edge[1];
            int parentV=find(parent,v);
            int parentU=find(parent,u);

            if(parentU==parentV){
                return edge;
            }else{
                union(parent,parentU,parentV);
            }
        } 
        return new int[2];
        
    }
    private int find(int[]parent,int x){
        if(parent[x]!=x){
            parent[x]=find(parent,parent[x]);
        }
        return parent[x];
    }
    private void union(int[]parent,int u,int v){
        if(u<v){
            parent[u]=v;
        }else{
            parent[v]=u;
        }
    }
}