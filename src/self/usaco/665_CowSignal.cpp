#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using pii = pair<int, int>;

#define pb push_back
#define all(x) begin(x), end(x)
#define sz(x) (int)(x).size()

void setIO(string name = "") {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  if (!name.empty()) {
    freopen((name + ".in").c_str(), "r", stdin);
    freopen((name + ".out").c_str(), "w", stdout);
  }
}

int main() {
  setIO("cowsignal");
  int m, n, k;
  cin >> m >> n >> k;
  for (int i = 0; i < m; i++) {
    string row;
    cin >> row;
    string ans = "";
    for (int j = 0; j < n; j++) {
      for (int repeat = 0; repeat < k; repeat++) {
        ans += row[j];
      }
    }
    for (int repeat = 0; repeat < k; repeat++) {
      cout << ans << '\n';
    }
  }
  return 0;
}
