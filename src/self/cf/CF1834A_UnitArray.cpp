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

  int ones = 0, mones = 0;

  for (int i = 0; i < n; i++) {
    int x;
    cin >> x;
    if (x == 1)
      ones++;
    else
      mones++;
  }

  int steps = 0;
  int sum = ones - mones;

  if (sum < 0) {
    int flips = (-sum + 1) / 2;
    steps += flips;
    ones += flips;
    mones -= flips;
  }

  if (mones % 2 != 0)
    steps++;

  cout << steps << '\n';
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
