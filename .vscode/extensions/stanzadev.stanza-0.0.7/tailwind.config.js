/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ['./src/webview/**/*.{ts,tsx}'],
  theme: {
    extend: {
      colors: {
        // VS Code theme colors as CSS variables
        // These are set by VS Code and automatically adapt to the user's theme
        vscode: {
          background: 'var(--vscode-sideBar-background, var(--vscode-editor-background))',
          foreground: 'var(--vscode-sideBar-foreground, var(--vscode-editor-foreground))',
          border: 'var(--vscode-panel-border, transparent)',
          'section-header-bg': 'var(--vscode-sideBarSectionHeader-background)',
          'section-header-border': 'var(--vscode-sideBarSectionHeader-border, var(--vscode-panel-border, transparent))',
          'editor-bg': 'var(--vscode-editor-background)',
          'input-bg': 'var(--vscode-input-background)',
          'input-fg': 'var(--vscode-input-foreground)',
          'input-border': 'var(--vscode-input-border, var(--vscode-panel-border))',
          'button-bg': 'var(--vscode-button-background)',
          'button-fg': 'var(--vscode-button-foreground)',
          'button-hover-bg': 'var(--vscode-button-hoverBackground)',
          'button-secondary-bg': 'var(--vscode-button-secondaryBackground)',
          'button-secondary-fg': 'var(--vscode-button-secondaryForeground)',
          'list-hover-bg': 'var(--vscode-list-hoverBackground)',
          'list-active-bg': 'var(--vscode-list-activeSelectionBackground)',
          'toolbar-hover-bg': 'var(--vscode-toolbar-hoverBackground)',
          link: 'var(--vscode-textLink-foreground)',
          description: 'var(--vscode-descriptionForeground)',
          focus: 'var(--vscode-focusBorder)',
          success: 'var(--vscode-testing-iconPassed, #10b981)',
          warning: 'var(--vscode-editorWarning-foreground, #f59e0b)',
          error: 'var(--vscode-errorForeground, #ef4444)',
        },
      },
      fontFamily: {
        vscode: 'var(--vscode-font-family)',
        'vscode-editor': 'var(--vscode-editor-font-family)',
      },
      fontSize: {
        vscode: 'var(--vscode-font-size, 13px)',
      },
      animation: {
        'spin-slow': 'spin 0.8s linear infinite',
        'fade-in': 'fadeIn 0.3s ease forwards',
        'fade-out': 'fadeOut 0.3s ease forwards',
        'slide-in': 'slideIn 0.3s ease forwards',
        'slide-in-right': 'slideInRight 0.3s ease forwards',
        'toast-pop': 'toastPop 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275) forwards',
        'success-pop': 'successPop 0.5s cubic-bezier(0.175, 0.885, 0.32, 1.275) forwards',
        bounce: 'bounce 0.6s ease',
        shimmer: 'shimmer 2s linear infinite',
        'confetti-fall': 'confettiFall 3s ease-out forwards',
        'progress-fill': 'progressFill 2s linear forwards',
      },
      keyframes: {
        fadeIn: {
          to: { opacity: '1' },
        },
        fadeOut: {
          to: { opacity: '0', transform: 'translateX(-10px)' },
        },
        slideIn: {
          from: { opacity: '0', transform: 'translateX(10px)' },
          to: { opacity: '1', transform: 'translateX(0)' },
        },
        slideInRight: {
          from: { opacity: '0', transform: 'translateX(100%)' },
          to: { opacity: '1', transform: 'translateX(0)' },
        },
        toastPop: {
          to: { transform: 'scale(1)' },
        },
        successPop: {
          '0%': { transform: 'scale(0)' },
          '50%': { transform: 'scale(1.2)' },
          '100%': { transform: 'scale(1)' },
        },
        bounce: {
          '0%, 100%': { transform: 'translateY(0)' },
          '50%': { transform: 'translateY(-10px)' },
        },
        shimmer: {
          '0%': { filter: 'brightness(1)' },
          '50%': { filter: 'brightness(1.2)' },
          '100%': { filter: 'brightness(1)' },
        },
        confettiFall: {
          '0%': { opacity: '1', transform: 'translateY(-20px) rotate(0deg)' },
          '100%': { opacity: '0', transform: 'translateY(400px) rotate(720deg)' },
        },
        progressFill: {
          to: { width: '100%' },
        },
      },
    },
  },
  plugins: [],
};

