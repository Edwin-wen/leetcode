// clang-format off
// ============================================================================
// 2408. 设计 SQL - 方法一：哈希表模拟
// 【算法思路】
// 为每张表维护三份信息：列数 cols[name]、下一个自增行号 nxt[name]（从 1 开始，删除行不回退），以及行号到行数据的映射 rows[name][rowId]。
// ins 校验表存在且列数匹配后写入并自增行号；rmv 直接从映射中删除指定 rowId；sel 校验表、行、列均合法后返回单元格否则返回「<null>」；exp 按 rowId 升序将所有现存行拼接为 CSV 格式。
// 【图示推演】
// 建表 one(2列)：cols[one]=2, nxt[one]=1, rows[one]={}
//   ins(one, [a, b]) -> id=1, rows[one]={1:[a,b]}, nxt=2
//   ins(one, [c, d]) -> id=2, rows[one]={1:[a,b], 2:[c,d]}, nxt=3
//   rmv(one, 1)      -> rows[one]={2:[c,d]} (nxt 仍为 3)
//   exp(one)         -> [「2,c,d」]
// 【复杂度分析】
// 时间复杂度：ins/rmv/sel 均为均摊 O(1)（C++ 用有序 map 为 O(log R)）；exp 为 O(R log R + C)，其中 R 为现存行数，C 为导出总单元格数。
// 空间复杂度：O(总插入单元格数)，用于存储各表现存数据。
// ============================================================================
// clang-format on

class SQL {
    private final Map<String, Integer> cols = new HashMap<>();
    private final Map<String, Map<Integer, List<String>>> rows = new HashMap<>();
    private final Map<String, Integer> nxt = new HashMap<>();

    public SQL(String[] names, int[] columns) {
        for (int i = 0; i < names.length; ++i) {
            cols.put(names[i], columns[i]);
            rows.put(names[i], new HashMap<>());
            nxt.put(names[i], 1);
        }
    }

    public boolean ins(String name, String[] row) {
        // 校验表名与列数合法性，分配自增行号写入
        if (!cols.containsKey(name) || row.length != cols.get(name)) {
            return false;
        }
        int id = nxt.get(name);
        rows.get(name).put(id, Arrays.asList(row));
        nxt.put(name, id + 1);
        return true;
    }

    public void rmv(String name, int rowId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table != null) {
            table.remove(rowId);
        }
    }

    public String sel(String name, int rowId, int columnId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null || !table.containsKey(rowId)) {
            return "<null>";
        }
        List<String> row = table.get(rowId);
        // 校验列号在 [1, row.size()] 范围内
        if (columnId < 1 || columnId > row.size()) {
            return "<null>";
        }
        return row.get(columnId - 1);
    }

    public String[] exp(String name) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null) {
            return new String[0];
        }
        List<Integer> ids = new ArrayList<>(table.keySet());
        // 对现存行号排序后按 CSV 格式拼接导出
        Collections.sort(ids);
        String[] ans = new String[ids.size()];
        for (int i = 0; i < ids.size(); ++i) {
            int id = ids.get(i);
            ans[i] = id + "," + String.join(",", table.get(id));
        }
        return ans;
    }
}

/**
 * Your SQL object will be instantiated and called as such:
 * SQL obj = new SQL(names, columns);
 * boolean param_1 = obj.ins(name,row);
 * obj.rmv(name,rowId);
 * String param_3 = obj.sel(name,rowId,columnId);
 * String[] param_4 = obj.exp(name);
 */
