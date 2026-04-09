<template>
  <div id="app">
    <div class="container">
      <header>
        <h1>Board Study Portal</h1>
        <p>글 등록, 목록 조회, 상세 정보를 한눈에 관리하세요.</p>
      </header>

      <section class="register-section card">
        <h3><i class="fas fa-edit"></i> 새로운 글 등록</h3>
        <div class="form-group">
          <label>제목</label>
          <input v-model="form.title" placeholder="제목을 입력하세요.">
        </div>
        <div class="form-group">
          <label>내용</label>
          <textarea v-model="form.content" placeholder="내용을 입력하세요." rows="4"></textarea>
        </div>
        <button class="btn btn-primary" @click="registerBoard">등록하기</button>
      </section>

      <section class="list-section card">
        <div class="list-header">
          <h3><i class="fas fa-list-ul"></i> 게시글 목록</h3>
          <button class="btn btn-secondary btn-sm" @click="fetchList">
            <i class="fas fa-sync-alt"></i> 새로고침
          </button>
        </div>
        <div class="table-wrapper">
          <table class="board-table">
            <thead>
              <tr>
                <th>번호</th>
                <th>제목</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in boardList" :key="item.idx">
                <td>{{ item.idx }}</td>
                <td class="text-left title-cell">{{ item.title }}</td>
                <td>
                  <button class="btn btn-outline btn-xs" @click="readBoard(item.idx)">
                    상세보기
                  </button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
        <div class="pagination-info">
          Total: {{ totalCount }} | Page: {{ currentPage }}
        </div>
      </section>

      <transition name="fade">
        <div v-if="detail" class="detail-modal" @click.self="detail = null">
          <div class="modal-content card">
            <header class="modal-header">
              <h3><i class="fas fa-file-alt"></i> 상세 정보</h3>
              <button class="close-btn" @click="detail = null">&times;</button>
            </header>
            <main class="modal-body">
              <div class="detail-item">
                <span class="label">번호:</span>
                <span class="value">{{ detail.idx }}</span>
              </div>
              <div class="detail-item">
                <span class="label">제목:</span>
                <span class="value">{{ detail.title }}</span>
              </div>
              <div class="detail-item-content">
                <span class="label">내용</span>
                <div class="content-box">{{ detail.content }}</div>
              </div>
            </main>
            <footer class="modal-footer">
              <button class="btn btn-secondary" @click="detail = null">닫기</button>
            </footer>
          </div>
        </div>
      </transition>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'App',
  data() {
    return {
      baseUrl: import.meta.env.VITE_BACKEND_URL,
      form: {
        title: '',
        content: ''
      },
      boardList: [],
      totalCount: 0,
      currentPage: 0,
      detail: null
    };
  },
  methods: {
    async registerBoard() {
      try {
        const res = await axios.post(`${this.baseUrl}/reg`, this.form);
        alert(`등록 성공! 생성된 번호: ${res.data.idx}`);
        this.form.title = '';
        this.form.content = '';
        this.fetchList();
      } catch (err) {
        console.error('Error registering board:', err);
        alert('등록 중 오류가 발생했습니다.');
      }
    },
    async fetchList() {
      try {
        const res = await axios.get(`${this.baseUrl}/list`, {
          params: { page: 0, size: 10 }
        });
        this.boardList = res.data.boardList;
        this.totalCount = res.data.totalCount;
        this.currentPage = res.data.currentPage;
      } catch (err) {
        console.error('Error fetching list:', err);
      }
    },
    async readBoard(idx) {
      try {
        const res = await axios.get(`${this.baseUrl}/read`, {
          params: { idx: idx }
        });
        this.detail = res.data;
      } catch (err) {
        console.error('Error reading board:', err);
      }
    }
  },
  mounted() {
    this.fetchList();
  }
};
</script>

<style>
/* 전역 스타일링 (간단하게) */
body {
  background-color: #f4f7f6;
  color: #333;
  margin: 0;
  padding: 0;
  -webkit-font-smoothing: antialiased;
}

#app {
  display: flex;
  justify-content: center;
  padding: 40px 20px;
}

.container {
  width: 100%;
  max-width: 900px;
  display: flex;
  flex-direction: column;
}

header {
  text-align: center;
  margin-bottom: 40px;
}

header h1 {
  font-weight: 700;
  margin-bottom: 5px;
  color: #2c3e50;
}

header p {
  color: #7f8c8d;
}

h3 {
  font-weight: 600;
  color: #34495e;
  margin-top: 0;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

h3 i {
  margin-right: 10px;
  font-size: 0.9em;
  color: #3498db;
}

/* 카드 스타일 */
.card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
  padding: 25px;
  margin-bottom: 30px;
}

/* 폼 스타일 */
.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  font-weight: 600;
  margin-bottom: 5px;
  color: #555;
  font-size: 0.9em;
}

.form-group input,
.form-group textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  box-sizing: border-box; /* 패딩 포함 크기 */
  transition: border-color 0.3s, box-shadow 0.3s;
}

.form-group input:focus,
.form-group textarea:focus {
  border-color: #3498db;
  outline: none;
  box-shadow: 0 0 5px rgba(52, 152, 219, 0.2);
}

/* 버튼 스타일 */
.btn {
  padding: 10px 20px;
  border-radius: 6px;
  font-weight: 600;
  cursor: pointer;
  transition: background-color 0.2s, transform 0.1s;
  border: none;
}

.btn:active {
  transform: translateY(1px);
}

.btn-primary {
  background-color: #3498db;
  color: white;
}

.btn-primary:hover {
  background-color: #2980b9;
}

.btn-secondary {
  background-color: #95a5a6;
  color: white;
}

.btn-secondary:hover {
  background-color: #7f8c8d;
}

.btn-outline {
  background-color: transparent;
  color: #3498db;
  border: 1px solid #3498db;
}

.btn-outline:hover {
  background-color: rgba(52, 152, 219, 0.1);
}

.btn-sm {
  padding: 6px 12px;
  font-size: 0.85em;
}

.btn-xs {
  padding: 4px 8px;
  font-size: 0.75em;
  border-radius: 4px;
}

/* 목록 스타일 */
.list-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.list-header h3 {
  margin: 0;
}

.board-table {
  width: 100%;
  border-collapse: collapse;
}

.board-table th,
.board-table td {
  padding: 12px 15px;
  text-align: center;
  border-bottom: 1px solid #eee;
}

.board-table th {
  background-color: #f8f9fa;
  color: #7f8c8d;
  font-size: 0.85em;
  font-weight: 700;
}

.board-table .text-left {
  text-align: left;
}

.title-cell {
  font-weight: 500;
  color: #2c3e50;
}

.board-table tr:hover td {
  background-color: #fbfdff;
}

.pagination-info {
  margin-top: 15px;
  text-align: right;
  font-size: 0.8em;
  color: #999;
}

/* 상세 모달 스타일 */
.detail-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  width: 90%;
  max-width: 500px;
  margin-bottom: 0;
  padding: 0;
}

.modal-header {
  padding: 20px;
  border-bottom: 1px solid #eee;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.modal-header h3 {
  margin: 0;
  font-size: 1.1em;
}

.close-btn {
  background: none;
  border: none;
  font-size: 1.5em;
  cursor: pointer;
  color: #aaa;
}

.close-btn:hover {
  color: #666;
}

.modal-body {
  padding: 20px;
}

.detail-item {
  margin-bottom: 10px;
  font-size: 0.95em;
}

.detail-item .label {
  font-weight: 700;
  color: #7f8c8d;
  margin-right: 10px;
}

.detail-item-content {
  margin-top: 15px;
}

.detail-item-content .label {
  display: block;
  font-weight: 700;
  color: #7f8c8d;
  margin-bottom: 10px;
}

.content-box {
  background-color: #f8f9fa;
  padding: 15px;
  border-radius: 6px;
  min-height: 100px;
  font-size: 0.95em;
  white-space: pre-wrap; /* 줄바꿈 유지 */
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  text-align: right;
}

/* 애니메이션 */
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.3s;
}
.fade-enter, .fade-leave-to {
  opacity: 0;
}

@media (max-width: 600px) {
  .board-table th:nth-child(2),
  .board-table td:nth-child(2) {
    max-width: 150px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}
</style>