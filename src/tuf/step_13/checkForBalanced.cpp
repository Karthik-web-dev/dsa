#include <bits/stdc++.h>
using namespace std;

struct Node {
public:
  int val;
  Node *left;
  Node *right;
  Node(int data) {
    val = data;
    left = nullptr;
    right = nullptr;
  }
  Node(int data, Node *l, Node *r) {
    val = data;
    left = l;
    right = r;
  }
};

Node *buildTree(vector<int> nodes) {
  if (nodes.empty() || nodes[0] == -1)
    return nullptr;

  Node *root = new Node(nodes[0]);
  queue<Node *> q;
  q.push(root);

  size_t i = 1;

  while (!q.empty() && i < nodes.size()) {
    Node *curr = q.front();
    q.pop();

    if (nodes[i] != -1) {
      curr->left = new Node(nodes[i]);
      q.push(curr->left);
    }
    i++;

    if (i < nodes.size() && nodes[i] != -1) {
      curr->right = new Node(nodes[i]);
      q.push(curr->right);
    }
    i++;
  }

  return root;
}

bool checkBalanced_brute(Node *root) {
  if (root == NULL)
    return true;
  int lh = findHleft(root->left);
  int rh = findHright(root->right);
  if (abs(lh - rh) > 1)
    return false;
  bool left = checkBalanced(root->left);
  bool right = checkBalanced(root->right);
  if (!left || !right)
    return false;
  return true;
}

int dfsheight(Node *root) {
  if (root == NULL)
    return true;
  int lh = dfsheight(root->left);
  if (lh == -1)
    return -1;
  int rh = dfsheight(root->right);
  if (rh == -1)
    return -1;
  if (abs(lh - rh) > 1)
    return -1;
  return 1 + max(rh, lh);
}

bool checkBalanced_optimal(Node *root) { return dfsheight(root) != -1; }

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  ifstream input("input.txt");
  ofstream output("output.txt");

  if (input.is_open()) {
    cin.rdbuf(input.rdbuf());
    cout.rdbuf(output.rdbuf());
  }

  int n;
  if (!(cin >> n))
    return 0;

  vector<int> input_data;

  for (int y = 0; y < n; y++) {
    if (cin) {
      int x;
      cin >> x;
      input_data.push_back(x);
    }
  }
  Node *root = buildTree(input_data);
  vector<int> out;
  bool recuri = checkBalanced_brute(root);

  cout << recuri;

  return 0;
}
