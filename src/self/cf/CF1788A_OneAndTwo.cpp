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
  int arr[n];

  int prod = 1;

  for (int i = 0; i < n; i++) {
    cin >> arr[i];
    prod *= arr[i];
  }

  int l = arr[0];        // = a1
  int r = prod / arr[0]; // = a2 * a3 * a4 * .... an
  int k = INT_MAX;

  for (int i = 1; i < n; i++) {
    if (l == r) {
      k = min(i, k);
      cout << k << endl;
      return;
    }

    if (l > r)
      break;

    l = l * arr[i];
    r = r / arr[i];
  }

  cout << -1 << endl;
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
