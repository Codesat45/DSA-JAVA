# Project Structure

## Root Directory

```
SALEZX-master/
├── .rules/              # Custom validation scripts
├── docs/                # Product requirements and documentation
├── public/              # Static assets (images, favicon)
├── server/              # Backend server (separate Node.js app)
├── src/                 # Frontend source code
├── supabase/            # Supabase migrations and functions
├── package.json         # Dependencies and scripts
├── vite.config.ts       # Vite configuration
├── tsconfig.json        # TypeScript configuration
├── tailwind.config.js   # Tailwind CSS configuration
└── biome.json           # Biome linter configuration
```

## Source Code Organization (`src/`)

### Core Application Files
- `main.tsx` - Application entry point
- `App.tsx` - Root component with routing setup
- `routes.tsx` - Route definitions
- `index.css` - Global styles and CSS variables

### Directory Structure

```
src/
├── components/          # React components
│   ├── common/         # Shared/reusable components
│   ├── dashboard/      # Dashboard-specific components
│   ├── layouts/        # Layout components
│   ├── manager/        # Manager console components
│   ├── ui/             # shadcn/ui components
│   └── [feature].tsx   # Feature-specific components
│
├── contexts/           # React Context providers
│   └── AuthContext.tsx # Authentication context
│
├── db/                 # Database configuration
│   └── supabase.ts     # Supabase client setup
│
├── hooks/              # Custom React hooks
│
├── lib/                # Utility libraries
│
├── pages/              # Page components (route components)
│
├── services/           # API service layer
│
├── types/              # TypeScript type definitions
│
└── utils/              # Utility functions
```

## Component Organization Patterns

### UI Components (`components/ui/`)
- shadcn/ui components (button, card, dialog, etc.)
- Radix UI primitives wrapped with custom styling
- Reusable across the application

### Feature Components
- Top-level feature components in `components/` root
- Examples: `AddLeadForm.tsx`, `SmartAddLeadSheet.tsx`, `DashboardGraph.tsx`

### Layout Components (`components/layouts/`)
- Page layouts and structural components
- Navigation, headers, footers

### Domain-Specific Components
- `components/dashboard/` - Dashboard widgets and charts
- `components/manager/` - Manager console features
- `components/common/` - Shared utilities (RouteGuard, IntersectObserver)

## Key Architectural Patterns

### Authentication
- Managed via `AuthContext` provider
- `RouteGuard` component protects routes
- Supabase handles auth state

### Routing
- Centralized route definitions in `routes.tsx`
- Lazy loading with React Suspense
- Route-based code splitting

### Styling Approach
- Tailwind utility classes
- CSS variables for theming (defined in `index.css`)
- Custom animations and glow effects
- Dark mode only (no light mode toggle)

### Data Flow
- Supabase client in `db/supabase.ts`
- Service layer in `services/` for API calls
- Context providers for global state
- React Hook Form for form state

## Path Aliases

Use `@/` prefix for imports from `src/`:

```typescript
import { Button } from '@/components/ui/button';
import { supabase } from '@/db/supabase';
import { useAuth } from '@/contexts/AuthContext';
```

## Documentation Files

Multiple markdown files in root document features and implementation:
- `*_GUIDE.md` - Implementation guides
- `*_SUMMARY.md` - Feature summaries
- `*_FIX.md` - Bug fix documentation
- `docs/prd.md` - Complete product requirements document

## Custom Validation

`.rules/` directory contains shell scripts for:
- `check.sh` - Custom validation checks
- `testBuild.sh` - Build verification
- `*.yml` - Configuration for specific features
