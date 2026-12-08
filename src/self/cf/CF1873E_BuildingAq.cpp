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
  cin >> n >> x;
  vector<int> nums(n);
  for (int i = 0; i < n; i++) {
    cin >> nums[i];
  }

  sort(nums.begin(), nums.end());
  vector<int> ps(n + 1);
  ps[0] = 0;
  ps[1] = nums[0];
  for (int i = 2; i <= n; i++) {
    ps[i] = nums[i - 1] + ps[i - 1];
  }

  int lo = 0;
  int hi = nums.size();
  while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    bool cond = nums[mid] * mid - ps[mid + 1];
    if (cond < x) {
      lo = mid + 1;
    } else if (cond > x) {
      hi = mid;
    } else {
      cout << lo - 1 << '\n';
      return;
    }
  }
  cout << lo - 1 << '\n';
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
