#include <bits/stdc++.h>
using namespace std;

vector<int> dijkstra_pq(int V, vector<vector<int>> adj[], int S) {
  priority_queue<pair<int, int>, vector<pair<int, int>>,
                 greater<pair<int, int>>>
      pq;
  vector<int> dist(V);
  for (int i = 0; i < V; i++)
    dist[i] = INT_MAX;
  dist[S] = 0;
  pq.push({0, S});

  while (!pq.empty()) {
    int dis = pq.top().first;
    int node = pq.top().second;
    pq.pop();

    for (auto it : adj[node]) {
      int edgew = it[1];
      int adjNode = it[0];

      if (dis + edgew < dist[adjNode]) {
        dist[adjNode] = dis + edgew;
        pq.push({dist[adjNode], adjNode});
      }
    }
  }
  return dist;
}
// T.C = O(E log V)
vector<int> dijkstra_set(int V, vector<vector<int>> adj[], int S) {}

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
