#include <bits/stdc++.h>
using namespace std;

class Node {};

vector<int> dfsTraversal_iterative(int V, vector<int> adj[]) {

  vector<int> visited(V, 0);
  vector<int> ans;
  stack<int> st;

  // Handle disconnected components
  for (int i = 0; i < V; i++) {

    if (visited[i] == 0) {

      st.push(i);

      // DFS traversal
      while (!st.empty()) {

        // 1. Get the top element
        int topnode = st.top();
        // 2. Pop it from stack
        st.pop();
        // 3. If already visited, continue
        if (visited[topnode] == 1)
          continue;
        // 4. Mark it visited
        visited[topnode] = 1;
        // 5. Add it to ans
        ans.push_back(topnode);
        // 6. Iterate through its neighbours
        for (auto neighbour : adj[topnode]) {
          if (visited[neighbour] == 0)
            st.push(neighbour);
          // Push only unvisited neighbours
        }
      }
    }
  }

  return ans;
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
