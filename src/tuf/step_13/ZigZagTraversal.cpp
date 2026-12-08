#include <bits/stdc++.h>
using namespace std;

using vi = vector<int>;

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

/*
 * Flag = 0 for Left to Right
 * Flag = 1 for Right to Left
 */

vector<vi> zigzagtraversal(Node *root) {
  vector<vi> result;
  if (root == NULL)
    return result;
  bool flag = true;

  queue<Node *> q;
  q.push(root);

  while (!q.empty()) {
    int size = q.size();
    vi row(size);
    for (int i = 0; i < size; i++) {
      Node *node = q.front();
      q.pop();

      int index = flag ? i : size - i - 1;

      row[index] = node->val;
      if (node->left) {
        q.push(node->left);
      }
      if (node->right) {
        q.push(node->right);
      }
    }
    flag = !flag;
    result.push_back(row);
  }
  return result;
}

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
  bool recuri = zigzagtraversal(root);

  cout << recuri;

  return 0;
}
