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

type SQL struct {
	cols   map[string]int
	rows   map[string]map[int][]string
	nextId map[string]int
}

func Constructor(names []string, columns []int) SQL {
	cols := map[string]int{}
	rows := map[string]map[int][]string{}
	nextId := map[string]int{}
	for i, name := range names {
		cols[name] = columns[i]
		rows[name] = map[int][]string{}
		nextId[name] = 1
	}
	return SQL{cols, rows, nextId}
}

func (this *SQL) Ins(name string, row []string) bool {
	c, ok := this.cols[name]
	// 校验表存在且列数匹配，合法则分配自增行号写入
	if !ok || len(row) != c {
		return false
	}
	id := this.nextId[name]
	this.nextId[name] = id + 1
	cp := append([]string(nil), row...)
	this.rows[name][id] = cp
	return true
}

func (this *SQL) Rmv(name string, rowId int) {
	if table, ok := this.rows[name]; ok {
		delete(table, rowId)
	}
}

func (this *SQL) Sel(name string, rowId int, columnId int) string {
	table, ok := this.rows[name]
	if !ok {
		return "<null>"
	}
	row, ok := table[rowId]
	// 表/行不存在或列号越界时返回「<null>」
	if !ok || columnId < 1 || columnId > len(row) {
		return "<null>"
	}
	return row[columnId-1]
}

func (this *SQL) Exp(name string) []string {
	table, ok := this.rows[name]
	if !ok || len(table) == 0 {
		return []string{}
	}
	ids := make([]int, 0, len(table))
	for id := range table {
		ids = append(ids, id)
	}
	// 对现存行号升序排序后拼接 CSV 格式字符串
	sort.Ints(ids)
	ans := make([]string, 0, len(ids))
	for _, id := range ids {
		s := strconv.Itoa(id)
		for _, cell := range table[id] {
			s += "," + cell
		}
		ans = append(ans, s)
	}
	return ans
}

/**
 * Your SQL object will be instantiated and called as such:
 * obj := Constructor(names, columns);
 * param_1 := obj.Ins(name,row);
 * obj.Rmv(name,rowId);
 * param_3 := obj.Sel(name,rowId,columnId);
 * param_4 := obj.Exp(name);
 */
