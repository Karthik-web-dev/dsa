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

int32_t main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);
#ifndef ONLINE_JUDGE
  freopen("input.txt", "r", stdin);
  freopen("output.txt", "w", stdout);
#endif

  int n;
  cin >> n;

  int x = 0, y = 0, z = 0;

  for (int i = 0; i < n; i++) {
    int xi = 0, yi = 0, zi = 0;
    cin >> xi >> yi >> zi;
    x += xi;
    y += yi;
    z += zi;
  }

  if ((x == 0) && (y == 0) && (z == 0)) {
    cout << "YES" << '\n';
  } else
    cout << "NO" << '\n';
  return 0;
}
