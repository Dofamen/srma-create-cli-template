# srma-cli-template

Template repository for the [srma-create](https://github.com/Dofamen/srma-create) CLI. Contains Spring Boot project templates that can be scaffolded with the CLI.

## Contents

- **registry.yaml** – Lists available templates and their paths (required at repo root).
- **templates/** – One subfolder per template; each contains a full Spring Boot project and a `template.yaml` metadata file.

## Using this repo with srma-create

1. Push this folder to GitHub (e.g. as `Dofamen/srma-create-cli-template`).

2. Configure the CLI to use this registry. Create or edit:
   - **Windows:** `%USERPROFILE%\.srma-create\config.json`
   - **Linux/macOS:** `~/.srma-create/config.json`

   Add:
   ```json
   {
     "registryUrl": "https://raw.githubusercontent.com/Dofamen/srma-create-cli-template/main/registry.yaml"
   }
   ```
   Replace `Dofamen/srma-create-cli-template` and `main` with your GitHub user/repo and branch if different.

3. In **registry.yaml** in this repo, set:
   - `repository: "https://github.com/YOUR_USER/YOUR_REPO"`
   - `defaultBranch: "main"` (or your default branch)

4. Run the CLI:
   ```bash
   srma-create list
   srma-create new my-project --template layered
   ```

## Adding more templates

1. Add a new folder under `templates/` (e.g. `templates/hexagonal/`).
2. Put a full Spring Boot project there with a `template.yaml` at the template root.
3. Add an entry to `registry.yaml` with `name`, `description`, and `path` (e.g. `path: "templates/hexagonal"`).

See the CLI documentation for the `template.yaml` format and placeholder conventions.
