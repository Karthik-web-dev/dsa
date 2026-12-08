#include <bits/stdc++.h>
using namespace std;

int prims(int V, vector<vector<int>> adj[]) {
  priority_queue<pair<int, int>, vector<pair<int, int>>,
                 greater<pair<int, int>>>
      pq;
  vector<int> vis(V, 0);
  pq.push({0, 0});
  int sum = 0;
  while (!pq.empty()) {
    auto it = pq.top();
    pq.pop();
    int node = it.second;
    int wt = it.first;

    if (vis[node] == 1)
      continue;
    vis[node] = 1;
    sum += wt;
    for (auto it : adj[node]) {
      int adjNode = it[0];
      int edw = it[1];
      if (!vis[adjNode]) {
        pq.push({edw, adjNode});
      }
    }
  }
  return sum;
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
