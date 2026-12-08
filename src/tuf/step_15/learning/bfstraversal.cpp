#include <bits/stdc++.h>
using namespace std;

vector<int> bfs_traversal(int V, vector<vector<int>> adj) {
  queue<int> q;
  vector<int> ans;
  vector<int> vis(V, 0);
  for (int i = 0; i < V; i++) {
    if (vis[i])
      continue;
    q.push(i);
    vis[i] = 1;
    while (!q.empty()) {
      int node = q.front();
      q.pop();
      if (vis[node])
        continue;
      vis[node] = 1;
      ans.push_back(node);
      for (auto it : adj[node]) {
        if (!vis[it]) {
          q.push(it);
          vis[it] = 1;
        }
      }
    }
  }
  return ans;
}

// Total time compelxity : O(N) [For the queue] + O(2E) [Saw in earlier stuff]

/*
 * For each node, the while loop runs multiple times based on the number of
edges connected to that node. Here's how it works:

In the first iteration, the loop runs for e1 edges, plus one extra operation for
pushing and popping the node. In the second iteration, it runs for e2 edges,
plus one extra operation for pushing and popping, and so on. Thus, the total
time complexity is the sum of all iterations:

(e1 + e2 + ... + en) + (1 + 1 + ... n times).
The sum of all the edges connected to each node is equal to the total number of
edges, which is 2E (since each edge is counted twice in an undirected graph).
Adding the n push/pop operations gives the final complexity:

O(V + 2E) because e1 + e2 + ... + en = 2E.
So, the overall complexity is O(V + 2E), which simplifies to O(V + E).
 * */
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
