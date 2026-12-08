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
  setIO("speedingticket");
  int n, m;
  vector<pii> nsegs(n);
  for (int i = 0; i < n; i++) {
    cin >> nsegs[i].first >> nsegs[i].second;
  }

  int remaining = 0;
  int exceed = INT_MIN;
  int j = 0;
  for (int i = 0; i < m; i++) {
    int miles, limit;

    remaining =
  }
  return 0;
}
