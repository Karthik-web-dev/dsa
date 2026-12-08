#include <bits/stdc++.h>
using namespace std;

vector<int> next_greater_element2(vector<int> arr) {
  vector<int> nge(arr.size());

  stack<int> st;
  int n = arr.size();
  for (int i = n - 1; i >= 0; i--) {
    while (!st.empty() && st.top() <= arr[i]) {
      st.pop();
    }

    if (st.empty())
      nge[i] = -1;
    else
      nge[i] = st.top();
    st.push(arr[i]);
  }
  return nge;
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

  vector<int> ans = next_greater_element2(input_data);

  for (size_t z = 0; z < input_data.size(); z++) {
    cout << ans[z] << '\n';
  }

  return 0;
} /*
   * T.C = O(2n), at worst case at max n elements can be removed from the stack.
   * st.pop() can only be performed at max of n elements. The addition of pops
   * will sum up to N, and throuhgout it will take another N ops
   *
   * S.C = O(n) + O(n) -> for storing the answer
   *
   * */
