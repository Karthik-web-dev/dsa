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
  vi nums(n);
  for (int i = 0; i < n; i++) {
    cin >> nums[i];
  }
  sort(nums.begin(), nums.end());
  int q;
  cin >> q;
  for (int i = 0; i < q; i++) {
    int lo = 0;
    int hi = nums.size();
    int target;
    cin >> target;

    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (nums[mid] <= target) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    cout << hi << '\n';
  }
}

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  solve();
  return 0;
}
