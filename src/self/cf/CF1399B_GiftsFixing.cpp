#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using ld = long double;
using pii = pair<int, int>;
using pll = pair<ll, ll>;
using vi = vector<int>;
using vll = vector<ll>;

#define all(x) (x).begin(), (x).end()
#define rall(x) (x).rbegin(), (x).rend()
#define sz(x) (int)(x).size()

const int INF = 1e9;
const ll LLINF = 1e18;
const int MOD = 1e9 + 7;

#ifdef LOCAL
#define dbg(x) cerr << #x << " = " << (x) << endl
#else
#define dbg(x)
#endif

void solve() {
  int n;
  cin >> n;

  int a[n];
  int minA = INT_MAX;
  for (int i = 0; i < n; i++) {
    int value;
    cin >> value;
    a[i] = value;

    if (minA > value)
      minA = value;
  }

  int b[n];
  int minB = INT_MAX;
  for (int j = 0; j < n; j++) {
    int value;
    cin >> value;
    b[j] = value;

    if (minB > value)
      minB = value;
  }

  cerr << minA << minB << '\n';

  int ans = 0;
  for (int i = 0; i < n; i++) {
    ans += max(a[i] - minA, b[i] - minB);
  }

  cout << ans << '\n';
}

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  int t = 1;
  cin >> t;
  while (t--) {
    solve();
  }
  return 0;
}
