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
public:
    unordered_map<string, int> cols;
    unordered_map<string, map<int, vector<string>>> rows;
    unordered_map<string, int> nxt;

    SQL(vector<string>& names, vector<int>& columns) {
        for (int i = 0; i < (int) names.size(); ++i) {
            cols[names[i]] = columns[i];
            nxt[names[i]] = 1;
        }
    }

    bool ins(string name, vector<string> row) {
        // 校验表名存在且插入行的列数与建表定义一致
        if (!cols.count(name) || (int) row.size() != cols[name]) {
            return false;
        }
        int id = nxt[name]++;
        rows[name][id] = std::move(row);
        return true;
    }

    void rmv(string name, int rowId) {
        if (rows.count(name)) {
            // 按行号删除记录，不影响自增 ID 计数器 nxt
            rows[name].erase(rowId);
        }
    }

    string sel(string name, int rowId, int columnId) {
        if (!rows.count(name) || !rows[name].count(rowId)) {
            return "<null>";
        }
        auto& row = rows[name][rowId];
        if (columnId < 1 || columnId > (int) row.size()) {
            return "<null>";
        }
        return row[columnId - 1];
    }

    vector<string> exp(string name) {
        vector<string> ans;
        if (!rows.count(name)) {
            return ans;
        }
        // 利用 std::map 的有序性按 rowId 升序导出 CSV 行
        for (auto& [id, row] : rows[name]) {
            string s = to_string(id);
            for (auto& cell : row) {
                s += "," + cell;
            }
            ans.push_back(s);
        }
        return ans;
    }
};

/**
 * Your SQL object will be instantiated and called as such:
 * SQL* obj = new SQL(names, columns);
 * bool param_1 = obj->ins(name,row);
 * obj->rmv(name,rowId);
 * string param_3 = obj->sel(name,rowId,columnId);
 * vector<string> param_4 = obj->exp(name);
 */
