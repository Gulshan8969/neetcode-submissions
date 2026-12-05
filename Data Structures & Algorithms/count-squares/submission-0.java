

class CountSquares {
    private Map<Integer, Integer> counts;
    private List<int[]> points;

    public CountSquares() {
        counts = new HashMap<>();
        points = new ArrayList<>();
    }

    public void add(int[] point) {
        int key = getKey(point[0], point[1]);
        counts.put(key, counts.getOrDefault(key, 0) + 1);
        points.add(new int[]{point[0], point[1]});
    }

    public int count(int[] point) {
        int px = point[0], py = point[1];
        int total = 0;

        for (int[] p : points) {
            int x = p[0], y = p[1];

            if (x == px || Math.abs(px - x) != Math.abs(py - y)) continue;

            total += counts.getOrDefault(getKey(x, py), 0)
                   * counts.getOrDefault(getKey(px, y), 0);
        }
        return total;
    }

    private int getKey(int x, int y) {
        return x * 1001 + y;  // unique if 0 <= x, y <= 1000
    }
}