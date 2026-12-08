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

void inorderTraversal(Node *root, vector<int> &out) {
  if (root == NULL)
    return;
  inorderTraversal(root->left, out);
  out.push_back(root->val);
  inorderTraversal(root->right, out);
}

void inorderTraversal_iterative(Node *root, vector<int> &out) {
  if (root == NULL)
    return;
  stack<Node *> st;
  Node *node = root;
  while (true) {
    if (node != NULL) {
      st.push(node);
      node = node->left;
    } else {
      if (st.empty())
        break;
      node = st.top();
      st.pop();
      out.push_back(node->val);
      node = node->right;
    }
  }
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
  inorderTraversal(root, out);

  for (size_t z = 0; z < out.size(); z++) {
    cout << out[z] << '\n';
  }

  return 0;
}
