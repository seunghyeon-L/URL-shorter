import { setupWorker } from 'msw/browser'
import { handlers } from './handlers'

// 위에서 만든 가짜 응답(handlers)을 사용하는 실행 도구를 만들어줘
export const worker = setupWorker(...handlers)