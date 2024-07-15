/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        dark: {
          900: '#06070B',
          800: '#0C0E14',
          700: '#151821',
          600: '#202430'
        },
        chronicle: {
          emerald: '#10B981',
          cyan: '#06B6D4',
          rose: '#F43F5E'
        }
      }
    },
  },
  plugins: [],
}
