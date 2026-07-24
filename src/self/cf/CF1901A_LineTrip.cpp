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
  int n, x;
  cin >> n;
  cin >> x;

  int arr[n];
  for (int i = 0; i < n; i++) {
    cin >> arr[i];
  }

  int mgap = arr[0];

  for (int i = 0; i < n - 1; i++) {
    mgap = std::max(mgap, arr[i + 1] - arr[i]);
  }

  int mrgap = 2 * (x - arr[n - 1]);
  cout << max(mrgap, mgap) << endl;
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
