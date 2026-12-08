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

uint8_t helper(int n) {
  int count = 0;
  while (n >= 10) {
    n /= 10;
    count++;
  }
  count++;
  uint8_t final = (count << 4) | n;
  return final;
}

void solve() {
  int n;
  cin >> n;
  uint8_t packed = helper(n);
  int no = (packed >> 4);
  int msd = packed & 15;

  int ans = (no - 1) * 9 + msd;
  cout << ans << '\n';
}

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  int t;
  cin >> t;
  while (t--) {
    solve();
  }

  return 0;
}
