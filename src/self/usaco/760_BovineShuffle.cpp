#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<long long>;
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
  setIO("shuffle");
  int n;
  cin >> n;
  vll cows(n);
  for (int i = 0; i < n; i++) {
    cin >> cows[i];
  }
  vll dest(n);
  for (int i = 0; i < n; i++) {
    int idx;
    cin >> idx;
    dest[idx - 1] = cows[i];
  }

  for (ll cow : dest)
    cout << cow << '\n';
  return 0;
}
