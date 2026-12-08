#include <bits/stdc++.h>
using namespace std;

void adjacency_matrix() {
  int n, m;
  cin >> n >> m;
  int adj[n + 1][m + 1];
  for (int i = 0; i < m; i++) {
    int u, v;
    cin >> u >> v;
    adj[u][v] = 1;
    adj[v][u] = 1;
  }
}

void adjacency_list() {
  int n, m;
  cin >> n >> m;
  vector<int> adj[n + 1];
  for (int i = 0; i < m; i++) {
    int u, v;
    cin >> u >> v;
    adj[u].push_back(v);
    adj[v].push_back(u);
  }
} // Space compelxity : O(2E)

// if directed graph :

void adjacency_list_directed() {
  int n, m;
  cin >> n >> m;
  vector<int> adj[n + 1];
  for (int i = 0; i < m; i++) {
    int u, v;
    cin >> u >> v;
    adj[u].push_back(v);
    // adj[v].push_back(u);
  }
} // Space Complexity : O(E)

// if weighted graph

void adjacency_matrix_weighted() {
  int n, m;
  cin >> n >> m;
  int adj[n + 1][m + 1];
  for (int i = 0; i < m; i++) {
    int u, v, w;
    cin >> u >> v >> w;
    adj[u][v] = w;
    adj[v][u] = w;
  }
}

void adjacency_list_weighted() {
  int n, m;
  cin >> n >> m;
  vector<pair<int>> adj[n + 1];
  for (int i = 0; i < m; i++) {
    int u, v, w;
    cin >> u >> v >> w;
    adj[u].push_back({v, w});
    adj[v].push_back({u, w});
  }
} // Space compelxity : O(2E)

int main() { return 0; }
