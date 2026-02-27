import { http, HttpResponse } from 'msw'

export const handlers = [
  // URL 단축 요청(POST)을 받았을 때의 가짜 동작
  http.post('/api/shorten', async ({ request }) => {
    const { originalUrl } = await request.json() as { originalUrl: string }

    console.log('가짜 서버가 받은 원본 주소:', originalUrl)

    return HttpResponse.json({
      // 우리가 합의한 변수명을 그대로 사용해 
      originalUrl: originalUrl,
      shortKey: 'abc123xyz789', // 가짜로 만든 26자리 문자열 예시
    })
  }),
]