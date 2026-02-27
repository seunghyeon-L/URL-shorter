import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App.tsx'
import './index.css'

async function enableMocking() {
  // Vite 환경에서 개발 모드(development)인지 확인해 [cite: 11]
  if (import.meta.env.MODE !== 'development') {
    return
  }

  // 브라우저 환경에서 작동할 worker를 비동기로 불러와 [cite: 23]
  const { worker } = await import('./mocks/browser')

  // 서비스 워커를 시작해. 이 작업이 완료된 후 앱을 렌더링해야 에러가 안 나.
  return worker.start()
}

enableMocking().then(() => {
  ReactDOM.createRoot(document.getElementById('root')!).render(
    <React.StrictMode>
      <App />
    </React.StrictMode>,
  )
})