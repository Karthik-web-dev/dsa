#include <bits/stdc++.h>
using namespace std;

vector<int> next_greater_element2(vector<int> arr) {
  vector<int> nge(arr.size());

  stack<int> st;
  int n = arr.size();
  for (int i = 2 * n - 1; i >= 0; i--) {
    while (!st.empty() && st.top() <= arr[i % n]) {
      st.pop();
    }
    if (i < n) {
      if (st.empty())
        nge[i] = -1;
      else
        nge[i] = st.top();
    }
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
}

/*
 *  T.C = O(4n) -> You push 2N elements and at max you can remove 2N elements so
the TC is O(4n)
 *  S.C = O(n)
 *  the Space Complexity can never go beyond O(n) for the stack as at any time
all the 2n elements can never be monotonically increasing or decreasing. So, at
some point will be popped out. Like for instance, 1 2 3 4 5 1 2 3 4 5, at max 5
elements can be in the stack, as after that all will be popped out.

So, the Space Complexity should be O(n) [Stack] + O(n) [NGE]
 * */
