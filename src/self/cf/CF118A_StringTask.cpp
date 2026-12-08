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
  string s;
  cin >> s;

  string ans;
  for (auto it : s) {
    if (tolower(it) == 'a' || tolower(it) == 'e' || tolower(it) == 'i' ||
        tolower(it) == 'o' || tolower(it) == 'u' || tolower(it) == 'y')
      continue;
    else {
      ans += '.';
      ans += tolower(it);
    }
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

  solve();
  return 0;
}
