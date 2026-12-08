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
  int n, k;
  string s;
  cin >> n >> k;
  cin >> s;

  int left = 0;
  int right = k - 1;

  int bcount = 0;

  for (int i = 0; i < k; i++) {
    if (s[i] == 'B')
      bcount++;
  }

  int max_count = bcount;

  while (right != n - 1) {
    if (s[left] == 'B')
      bcount--;
    left++;
    right++;
    if (s[right] == 'B')
      bcount++;

    max_count = max(max_count, bcount);
  }

  cout << k - max_count << '\n';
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
