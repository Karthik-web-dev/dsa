#include <bits/stdc++.h>
using namespace std;

void dfs(int node, vector<vector<int>> &adjLs, int vis[]) {
  vis[node] = 1;
  for (auto it : adjLs[node]) {
    if (!vis[it]) {
      dfs(it, adjLs, vis);
    }
  }
}

int numberOfProvinces(vector<vector<int>> adj, int V) {
  vector<int> adjLs[V];
  // Conversion frpm adj matrix to adj list
  for (int i = 0; i < V; i++) {
    for (int j = 0; j < V; j++) {
      if (adj[i][j] == 1 && i != j) {
        adjLs[i].push_back(j);
        adjLs[j].push_back(i);
      }
    }
  }
  int vis[V] = {0};
  int cnt = 0;
  for (int i = 0; i < V; i++) {
    if (!vis[i]) {
      dfs(i, adjLs, vis);
      cnt++;
    }
  }
}

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  ifstream input("input.txt");
  ofstream output("output.txt");

  if (input.is_open()) {
    cin.rdbuf(input.rdbuf());
    cout.rdbuf(output.rdbuf());
  }

  int n;
  if (!(cin >> n))
    return 0;

  vector<int> input_data;

  for (int y = 0; y < n; y++) {
    if (cin) {
      int x;
      cin >> x;
      input_data.push_back(x);
    }
  }

  for (int z = 0; z < input_data.size(); z++) {
    cout << input_data[z] << '\n';
  }

  return 0;
}
