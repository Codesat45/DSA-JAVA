# Technology Stack

## Frontend

### Core Framework
- **React 18** with TypeScript
- **Vite** as build tool and dev server
- **React Router v7** for routing

### UI & Styling
- **Tailwind CSS** for styling with custom theme
- **Radix UI** components for accessible primitives
- **shadcn/ui** component patterns
- **Framer Motion / Motion** for animations
- **Lucide React** for icons

### State Management & Data
- **Supabase** for backend (database, auth, real-time)
- **React Hook Form** with Zod validation
- **Axios** and **ky** for HTTP requests

### Key Libraries
- **date-fns** for date manipulation
- **recharts** for data visualization
- **react-leaflet** + **leaflet** for maps
- **html2canvas** for screenshots
- **qrcode** for QR generation
- **sonner** for toast notifications

## Backend

### Database & Auth
- **Supabase** (PostgreSQL)
- Environment variables for configuration:
  - `VITE_SUPABASE_URL`
  - `VITE_SUPABASE_ANON_KEY`

### Custom Packages
- **miaoda-auth-react** for authentication
- **miaoda-sc-plugin** for development tooling

## Development Tools

### Code Quality
- **Biome** for linting (limited rules enabled)
- **TypeScript ~5.9.3** for type checking
- Path aliases: `@/*` maps to `./src/*`

### Build & Dev Commands

```bash
# Start development server
npm run dev

# Run linting and checks (DO NOT use npm run build)
npm run lint

# What lint does:
# 1. TypeScript type checking (tsgo -p tsconfig.check.json)
# 2. Biome linting (npx biome lint)
# 3. Custom checks (.rules/check.sh)
# 4. Tailwind CSS syntax validation
# 5. Test build (.rules/testBuild.sh)
```

### Important Notes

- **DO NOT use `npm run build`** - it's intentionally disabled
- Use `npm run lint` to validate code before committing
- Development server runs on Vite with HMR
- Custom shell scripts in `.rules/` directory for validation

## Configuration Files

- `vite.config.ts` - Vite configuration with React, SVGR, and custom plugins
- `tsconfig.json` - TypeScript base configuration
- `tsconfig.app.json` - Frontend TypeScript config
- `tsconfig.check.json` - TypeScript config for linting
- `tailwind.config.js` - Tailwind with custom theme, animations, and plugins
- `biome.json` - Biome linter configuration
- `components.json` - shadcn/ui component configuration
- `postcss.config.js` - PostCSS with Tailwind

## Environment Setup

### Requirements
- Node.js ≥ 20
- npm ≥ 10

### Installation
```bash
npm i
```

### Running the App
```bash
# Standard way
npm run dev -- --host 127.0.0.1

# Alternative if above fails
npx vite --host 127.0.0.1
```
