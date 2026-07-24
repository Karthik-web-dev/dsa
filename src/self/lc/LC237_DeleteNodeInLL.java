class listnode {
    int val;
    listnode next;

    listnode(int x) {
        val = x;
    }
}

class solution {
    public void deletenode(listnode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}

/*
 * key insight :
 * how to become another person in the world? two steps.
 * one, change your appearance to whom you want to be.
 * two, kill that person.
 */
