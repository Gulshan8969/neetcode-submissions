public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        build(root, sb);
        return sb.toString();
    }

    private void build(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");          // mark an empty child
            return;
        }
        sb.append(node.val).append(",");
        build(node.left, sb);
        build(node.right, sb);
    }

    private int idx = 0;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx = 0;
        return read(data.split(","));
    }

    private TreeNode read(String[] vals) {
        String s = vals[idx++];       // take the next value
        if (s.equals("#")) return null;

        TreeNode node = new TreeNode(Integer.parseInt(s));
        node.left = read(vals);
        node.right = read(vals);
        return node;
    }
}