public class DairyFarm {
    private final Cow root;

    public DairyFarm(int cowId, String nickName) {
        root = new Cow(cowId, nickName);
    }

    public void giveBirth(int parentCowId, int childCowId, String childNickName) {
        Cow parent = findCow(root, parentCowId);

        if (parent == null || !parent.alive) {
            System.out.println("Error: Parent " + parentCowId + " doesn't exist or is dead!");
            return;
        }

        Cow child = new Cow(childCowId, childNickName);

        if (parent.firstChild == null) {
            parent.firstChild = child;
        } else {
            Cow current = parent.firstChild;
            while (current.sibling != null) {
                current = current.sibling;
            }
            current.sibling = child;
        }
    }

    public void endLifeSpan(int cowId) {
        Cow cow = findCow(root, cowId);
        if (cow != null) {
            cow.alive = false;
        }
    }

    private Cow findCow(Cow current, int cowId) {
        if (current == null) return null;
        if (current.cowId == cowId) return current;
        Cow found = findCow(current.firstChild, cowId);
        if (found != null) return found;

        return findCow(current.sibling, cowId);
    }

    public void printFarm() {
        printCow(root, 0);
    }

    private void printCow(Cow current, int level) {
        if (current == null) return;

        if (current.alive) {
            printIndent(level);
            System.out.println("CowId: " + current.cowId + " NickName: " + current.nickName + " (Alive)");
            printCow(current.firstChild, level + 1);
        } else {
            printChildrenOfDead(current.firstChild, level);
        }
        printCow(current.sibling, level);
    }

    private void printChildrenOfDead(Cow child, int level) {
        if (child == null) return;
        System.out.println("--- Notice: The following cows' parent has passed away ---");
        Cow current = child;
        while (current != null) {
            printCow(current, level);
            current = current.sibling;
        }
    }

    private void printIndent(int level) {
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }
    }
}