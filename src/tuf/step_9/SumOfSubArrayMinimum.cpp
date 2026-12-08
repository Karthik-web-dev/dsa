#include <bits/stdc++.h>
using namespace std;

vector<int> nse(vector<int> inp) {
  vector<int> nextSmallerElement(inp.size());
  stack<int> st;
  for (int i = inp.size() - 1; i >= 0; i--) {
    while (!st.empty() && inp[i] <= inp[st.top()]) {
      st.pop();
    }

    if (st.empty()) {
      nextSmallerElement[i] = inp.size();
    } else {
      nextSmallerElement[i] = st.top();
    }
    st.push(i);
  }
  return nextSmallerElement;
}

vector<int> pse(vector<int> inp) {
  vector<int> previousSmallerElement(inp.size());
  stack<int> st;
  for (int i = 0; i < inp.size(); i++) {
    while (!st.empty() && inp[st.top()] > inp[i]) {
      st.pop();
    }
    if (st.empty()) {
      previousSmallerElement[i] = -1;
    } else {
      previousSmallerElement[i] = st.top();
    }
    st.push(i);
  }
  return previousSmallerElement;
}

int mod = 1e9 + 7;
int sumofsubarraymin(vector<int> inp) {
  vector<int> prevse = pse(inp);
  vector<int> nextse = nse(inp);
  int total = 0;
  for (int i = 0; i < inp.size(); i++) {
    int left = i - prevse[i];
    int right = nextse[i] - i;
    total = (total + (left * right * 1ll * inp[i]) % mod) % mod;
  }
  return total;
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
